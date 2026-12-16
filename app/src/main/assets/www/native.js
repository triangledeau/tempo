/* Pont entre la page et l'appli Android (objet window.TempoNative injecté par MainActivity). */
(function(){
  const N=window.TempoNative;if(!N)return;
  const $=id=>document.getElementById(id);
  const on=id=>{const el=$(id);return !!el&&el.classList.contains('on')};
  const visible=id=>{const el=$(id);return !!el&&!el.classList.contains('hidden')};

  // Vibrations : le moteur web d'Android ne les rend pas toujours, on passe par le natif.
  try{Object.defineProperty(navigator,'vibrate',{configurable:true,value:p=>{try{N.vibrate(JSON.stringify(p))}catch(e){}return true}})}catch(e){}

  // Écran toujours allumé pendant une partie.
  let awake=null;
  const sync=()=>{const a=visible('game');if(a!==awake){awake=a;N.keepAwake(a)}};
  new MutationObserver(sync).observe($('game'),{attributes:true,attributeFilter:['class']});sync();

  // Bouton retour d'Android : ferme ce qui est ouvert, sinon remonte d'un écran.
  window.tempoBack=function(){
    if(on('cSheet')){$('cSheet').classList.remove('on');return true}
    if(on('sheet')){$('mClose').click();return true}
    if(on('vOrder')){$('oCancel').click();return true}
    if(visible('setup')){$('bBack1').click();return true}
    if(visible('game')){$('bMenu').click();return true}
    if(visible('end')){$('bHome').click();return true}
    return false
  };
})();

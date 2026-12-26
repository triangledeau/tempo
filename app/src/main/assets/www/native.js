/* Pont entre la page et l'appli Android (objet window.TempoNative injecté par MainActivity). */
(function(){
  const N=window.TempoNative;if(!N)return;
  const $=id=>document.getElementById(id);
  const on=id=>{const el=$(id);return !!el&&el.classList.contains('on')};
  const visible=id=>{const el=$(id);return !!el&&!el.classList.contains('hidden')};

  // Vibrations : le moteur web d'Android ne les rend pas toujours, on passe par le natif.
  try{Object.defineProperty(navigator,'vibrate',{configurable:true,value:p=>{try{N.vibrate(JSON.stringify(p))}catch(e){}return true}})}catch(e){}

  // L'écran allumé est piloté par la page (syncAwake → TempoNative.keepAwake).

  // Bouton retour d'Android : ferme ce qui est ouvert, sinon remonte d'un écran.
  window.tempoBack=function(){
    if(on('artV')){$('artCancel').click();return true}
    if(on('cSheet')){$('cSheet').classList.remove('on');return true}
    if(on('sheet')){$('mClose').click();return true}
    if(on('vSolve')){$('svBack').click();return true}
    if(on('vOrder')){$('oCancel').click();return true}
    if(on('win')){$('bWinGo').click();return true}
    if(on('vTie')){$('tieBack').click();return true}
    if(visible('score')){$('bBackS').click();return true}
    if(visible('setup')){$('bBack1').click();return true}
    if(visible('lib')){$('bBackLib').click();return true}
    if(visible('game')){$('bMenu').click();return true}
    if(visible('end')){$('bHome').click();return true}
    return false
  };
})();

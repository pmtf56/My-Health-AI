window.__dbg&&__dbg('v4-parsed-OK');
try{

(function(){
'use strict';window.__dbg&&__dbg('iife-start');
var KEY='mhai2';
var MOODS=['\ud83d\ude1e','\ud83d\ude15','\ud83d\ude10','\ud83d\ude42','\ud83d\ude04'];
var ACT=['\u1014\u100a\u103a\u1038','\u1021\u101c\u101a\u103a\u1021\u101c\u1010\u103a','\u1019\u103b\u102c\u1038'];
var WD=['\u1014\u103d\u1031','\u101c\u102c','\u1002\u102b','\u1017\u102f\u1012\u1039\u1013','\u1000\u103c\u102c','\u101e\u1031\u102c','\u1005\u1014\u1031'];
var TYPES={water:{i:'\ud83d\udca7',t:'\u101b\u1031\u101e\u1031\u102c\u1000\u103a\u101b\u1014\u103a'},med:{i:'\ud83d\udc8a',t:'\u1006\u1031\u1038\u101e\u1031\u102c\u1000\u103a\u101b\u1014\u103a'},sleep:{i:'\ud83d\ude34',t:'\u1021\u102d\u1015\u103a\u101b\u1014\u103a \u1015\u103c\u1004\u103a\u1006\u1004\u103a\u101b\u1014\u103a'},move:{i:'\ud83d\udeb6',t:'\u101c\u103e\u102f\u1015\u103a\u101b\u103e\u102c\u1038\u101b\u1014\u103a'},appt:{i:'\ud83d\udcc5',t:'\u101b\u1000\u103a\u1001\u103b\u102d\u1014\u103a\u1038'},other:{i:'\u23f0',t:''}};
var RF_MED=['\u101b\u1004\u103a\u1018\u1010\u103a\u1021\u1031\u102c\u1004\u1037\u103a','\u101b\u1004\u103a\u1018\u1010\u103a \u1021\u1031\u102c\u1004\u1037\u103a','\u1021\u101e\u1000\u103a\u101b\u103e\u1030\u1000\u103b\u1015\u103a','\u1021\u101e\u1000\u103a\u101b\u103e\u1030 \u1000\u103b\u1015\u103a','\u1021\u101e\u1000\u103a\u101b\u103e\u1030\u1019\u101d','\u1021\u101e\u1000\u103a\u101b\u103e\u1030\u1001\u1000\u103a','\u101e\u1010\u102d\u101c\u1005\u103a','\u101e\u1010\u102d\u1019\u1031\u1037','\u101c\u1031\u1016\u103c\u1010\u103a','\u1019\u103b\u1000\u103a\u1014\u103e\u102c\u1010\u1005\u103a\u1016\u1000\u103a','\u101e\u103d\u1031\u1038\u1021\u1019\u103b\u102c\u1038\u1000\u103c\u102e\u1038\u1011\u103d\u1000\u103a','\u101e\u103d\u1031\u1038\u1021\u1014\u103a','chest pain',"can't breathe",'cannot breathe','stroke','unconscious'];
var RF_CRISIS=['\u101e\u1031\u1001\u103b\u1004\u103a','\u1021\u101e\u1000\u103a\u1019\u101b\u103e\u1004\u103a\u1001\u103b\u1004\u103a','\u1000\u102d\u102f\u101a\u1037\u103a\u1000\u102d\u102f\u101a\u103a\u1000\u102d\u102f\u101e\u1010\u103a','\u1000\u102d\u102f\u101a\u1037\u103a\u1000\u102d\u102f\u101a\u103a\u1000\u102d\u102f \u101e\u1010\u103a','\u1000\u102d\u102f\u101a\u1037\u103a\u1000\u102d\u102f\u101a\u103a\u1000\u102d\u102f\u1011\u102d\u1001\u102d\u102f\u1000\u103a','suicide','kill myself','self-harm','self harm'];

var $=function(s,r){return (r||document).querySelector(s)};
var pad=function(n){return String(n).padStart(2,'0')};
function dstr(d){d=d||new Date();return d.getFullYear()+'-'+pad(d.getMonth()+1)+'-'+pad(d.getDate())}
function parseDs(ds){var p=ds.split('-').map(Number);return new Date(p[0],p[1]-1,p[2])}
function addDays(ds,n){var d=parseDs(ds);d.setDate(d.getDate()+n);return dstr(d)}
function today(){return dstr()}
function lastDays(n){var a=[],t=today();for(var i=n-1;i>=0;i--)a.push(addDays(t,-i));return a}
function el(tag,props){
  var e=document.createElement(tag);props=props||{};
  Object.keys(props).forEach(function(k){var v=props[k];
    if(k==='class')e.className=v;else if(k==='text')e.textContent=v;
    else if(k.slice(0,2)==='on')e.addEventListener(k.slice(2),v);
    else if(v!==false&&v!=null)e.setAttribute(k,v===true?'':v)});
  for(var i=2;i<arguments.length;i++){var c=arguments[i];if(c==null||c===false)continue;
    (Array.isArray(c)?c:[c]).forEach(function(x){e.append(x&&x.nodeType?x:document.createTextNode(String(x)))})}
  return e}
function on(sel,ev,fn){$(sel).addEventListener(ev,fn)}
function N(){return window.Native||null}

/* ---------- state ---------- */
function defaults(){return{v:2,nextId:100,
  profile:{name:'\u1016\u103c\u102d\u102f\u1038\u1019\u1004\u103a\u1038\u101e\u1030',waterGoal:8,sleepGoal:7},
  days:{},
  habits:[{id:'h1',title:'\u101c\u1019\u103a\u1038\u101c\u103b\u103e\u1031\u102c\u1000\u103a\u101b\u1014\u103a'},{id:'h2',title:'\u1021\u102d\u1015\u103a\u1001\u103b\u102d\u1014\u103a\u1021\u1010\u103d\u1000\u103a \u1015\u103c\u1004\u103a\u1006\u1004\u103a\u101b\u1014\u103a'}],
  reminders:[],chat:[],
  settings:{endpoint:'',token:'',includeSummary:false,provider:'firebase',fbModel:'gemini-3.5-flash'},
  lock:{salt:'',hash:''}}}
function load(){
  var d=defaults();
  try{var r=JSON.parse(localStorage.getItem(KEY));
    if(r&&r.v===2){d.nextId=r.nextId||100;d.days=r.days||{};d.habits=Array.isArray(r.habits)?r.habits:d.habits;
      d.reminders=Array.isArray(r.reminders)?r.reminders:[];d.chat=Array.isArray(r.chat)?r.chat:[];
      Object.assign(d.profile,r.profile||{});Object.assign(d.settings,r.settings||{});Object.assign(d.lock,r.lock||{})}}catch(e){}
  return d}
var S=load();
function save(){try{localStorage.setItem(KEY,JSON.stringify(S))}catch(e){toast('\u101e\u102d\u1019\u103a\u1038\u101c\u102d\u102f\u1037\u1019\u101b\u1015\u102b (\u1016\u102f\u1014\u103a\u1038\u1019\u103e\u102c \u1014\u1031\u101b\u102c\u1019\u101c\u1031\u102c\u1000\u103a\u1014\u102d\u102f\u1004\u103a\u1015\u102b)')}}
function nextId(){S.nextId=(S.nextId||100)+1;return S.nextId}
function dayRec(ds,create){var d=S.days[ds];if(!d&&create){d=S.days[ds]={water:0,done:{}}}if(d&&!d.done)d.done={};return d}

/* ---------- UI helpers ---------- */
var toastTimer;
function toast(msg){var t=$('.toast');if(t)t.remove();t=el('div',{class:'toast',text:msg});document.body.append(t);clearTimeout(toastTimer);toastTimer=setTimeout(function(){t.remove()},2200)}
var tab='home',modals=0;
function syncBack(){var n=N();if(n&&n.setCanGoBack){try{n.setCanGoBack(modals>0||tab!=='home')}catch(e){}}}
function ask(msg,okText,danger){
  return new Promise(function(res){
    var ov=el('div',{class:'overlay modal'});
    function done(v){ov.remove();modals--;syncBack();res(v)}
    ov._close=function(){done(false)};
    ov.append(el('div',{class:'dlg'},el('p',{text:msg}),
      el('div',{class:'row'},
        el('button',{class:'btn ghost',text:'\u1019\u101c\u102f\u1015\u103a\u1010\u1031\u102c\u1037\u1018\u1030\u1038',onclick:function(){done(false)}}),
        el('button',{class:'btn'+(danger?' danger':''),text:okText||'\u1021\u1010\u100a\u103a\u1015\u103c\u102f\u1019\u101a\u103a',onclick:function(){done(true)}}))));
    document.body.append(ov);modals++;syncBack()})}
window.__back=function(){
  var m=document.querySelectorAll('.modal');
  if(m.length){m[m.length-1]._close();return true}
  if(tab!=='home'){showTab('home');return true}
  return false};

/* ---------- PIN lock ---------- */
function fallbackHash(s){var h=2166136261;for(var i=0;i<s.length;i++){h^=s.charCodeAt(i);h=Math.imul(h,16777619)}return (h>>>0).toString(16)}
function hashPin(s){try{var n=N();if(n&&n.sha256){var r=n.sha256(s);if(r)return r}}catch(e){}return fallbackHash(s)}
function randSalt(){var a=new Uint8Array(8);crypto.getRandomValues(a);return Array.prototype.map.call(a,function(x){return pad(x.toString(16))}).join('')}
var failCount=0,lockedUntil=0;
function lockApp(){
  if(!S.lock.hash)return;
  $('#lock').style.display='flex';$('#lockPin').value='';$('#lockMsg').textContent='';}
window.__lock=lockApp;
function tryUnlock(){
  var now=Date.now();
  if(now<lockedUntil){$('#lockMsg').textContent='\u1001\u100f\u1005\u1031\u102c\u1004\u1037\u103a\u1015\u102b ('+Math.ceil((lockedUntil-now)/1000)+' \u1005\u1000\u1039\u1000\u1014\u1037\u103a)';return}
  var pin=$('#lockPin').value;
  if(hashPin(S.lock.salt+pin)===S.lock.hash){failCount=0;$('#lock').style.display='none';$('#lockPin').value=''}
  else{failCount++;$('#lockPin').value='';
    if(failCount>=5){lockedUntil=Date.now()+30000;failCount=0;$('#lockMsg').textContent='\u1021\u1000\u103c\u102d\u1019\u103a\u101b\u1031\u1019\u103b\u102c\u1038\u101c\u103d\u1014\u103a\u1038\u101e\u100a\u103a\u104b \u1043\u1040 \u1005\u1000\u1039\u1000\u1014\u1037\u103a \u1005\u1031\u102c\u1004\u1037\u103a\u1015\u102b\u104b'}
    else $('#lockMsg').textContent='PIN \u1019\u1019\u103e\u1014\u103a\u1015\u102b\u104b'}}
function applySecure(){var n=N();if(n&&n.setSecure){try{n.setSecure(!!S.lock.hash)}catch(e){}}}
document.addEventListener('visibilitychange',function(){
  if(document.hidden)lockApp();
  else if(lastDay!==today()){renderAll();fillCheckin()}});

/* ---------- tabs ---------- */
var lastDay=today();
function showTab(name){
  tab=name;
  document.querySelectorAll('.tab').forEach(function(s){s.classList.toggle('active',s.id==='t-'+name)});
  document.querySelectorAll('#nav button').forEach(function(b){b.classList.toggle('on',b.dataset.tab===name)});
  if(name==='home'){renderHome();if(lastDay!==today()){fillCheckin()}}
  if(name==='report')renderReport();
  if(name==='reminders')renderReminders();
  if(name==='ai')renderAI();
  if(name==='settings')renderSettings();
  window.scrollTo(0,0);syncBack()}
function renderAll(){lastDay=today();renderHome();renderReport();renderReminders();renderAI();renderSettings()}

/* ---------- HOME ---------- */
function streak(){var n=0,ds=today();if(!(S.days[ds]&&S.days[ds].ci))ds=addDays(ds,-1);
  while(S.days[ds]&&S.days[ds].ci){n++;ds=addDays(ds,-1)}return n}
var pickedMood=0;
function setMoodUI(v){pickedMood=v||0;document.querySelectorAll('#moodPick button').forEach(function(b){b.classList.toggle('on',+b.dataset.v===pickedMood)})}
function fillCheckin(){
  lastDay=today();var d=dayRec(today())||{};
  $('#sleep').value=d.sleep!=null?d.sleep:'';
  $('#activity').value=ACT.indexOf(d.act)>=0?d.act:'\u1021\u101c\u101a\u103a\u1021\u101c\u1010\u103a';
  $('#note').value=d.note||'';setMoodUI(d.mood)}
function saveCheckin(){
  var d=dayRec(today(),true),v=$('#sleep').value.trim(),n=parseFloat(v);
  d.sleep=(v===''||isNaN(n))?null:Math.min(24,Math.max(0,n));
  d.act=$('#activity').value;d.mood=pickedMood||null;d.note=$('#note').value.slice(0,500);d.ci=true;
  save();renderHome();toast('\u101e\u102d\u1019\u103a\u1038\u1015\u103c\u102e\u1038\u1015\u102b\u1015\u103c\u102e \u2713')}
function renderHome(){
  var d=dayRec(today())||{},g=S.profile.waterGoal,w=d.water||0;
  $('#greet').textContent='\u1019\u1004\u103a\u1039\u1002\u101c\u102c\u1015\u102b\u104a '+S.profile.name;
  $('#st-streak').textContent=streak();
  $('#st-water').textContent=w+'/'+g;
  $('#st-ci').textContent=d.ci?'\u2713':'\u2014';
  $('#waterNum').textContent=w;$('#waterGoalLbl').textContent=g;
  $('#waterBar').style.width=Math.min(100,Math.round(w*100/g))+'%';
  var box=$('#habitList');box.textContent='';
  if(!S.habits.length)box.append(el('p',{class:'mut',text:'\u1005\u102c\u101b\u1004\u103a\u1038\u1019\u101b\u103e\u102d\u101e\u1031\u1038\u1015\u102b\u104b \u1021\u1031\u102c\u1000\u103a\u1019\u103e\u102c \u1011\u100a\u1037\u103a\u1015\u102b\u104b'}));
  S.habits.forEach(function(h){
    var done=!!(d.done&&d.done[h.id]);
    box.append(el('div',{class:'item'+(done?' done':'')},
      el('input',{type:'checkbox',checked:done,onchange:function(e){var r=dayRec(today(),true);r.done[h.id]=e.target.checked;save();renderHome()}}),
      el('span',{class:'t',text:h.title}),
      el('button',{class:'x','aria-label':'\u1016\u103b\u1000\u103a',text:'\u2715',onclick:function(){
        ask('"'+h.title+'" \u1000\u102d\u102f \u1005\u102c\u101b\u1004\u103a\u1038\u1019\u103e \u1016\u103b\u1000\u103a\u1019\u101c\u102c\u1038\u104b','\u1016\u103b\u1000\u103a\u1019\u101a\u103a',true).then(function(ok){if(ok){S.habits=S.habits.filter(function(x){return x.id!==h.id});save();renderHome()}})}})))})}
function addWater(n){var d=dayRec(today(),true);d.water=Math.max(0,Math.min(99,(d.water||0)+n));save();renderHome()}
function addHabit(){var v=$('#newHabit').value.trim();if(!v)return;S.habits.push({id:'h'+nextId(),title:v.slice(0,60)});$('#newHabit').value='';save();renderHome()}

/* ---------- REPORT ---------- */
var NS='http://www.w3.org/2000/svg';
function sv(tag,attrs,text){var e=document.createElementNS(NS,tag);Object.keys(attrs).forEach(function(k){e.setAttribute(k,attrs[k])});if(text!=null)e.textContent=text;return e}
function drawChart(host,days,vals,o){
  host.textContent='';
  var W=340,H=172,top=24,bot=40,L=6,R=6,ph=H-top-bot,slot=(W-L-R)/days.length,bw=Math.min(30,slot*0.6),mx=o.max;
  var g=sv('svg',{viewBox:'0 0 '+W+' '+H,width:'100%',role:'img','aria-label':o.label});
  g.append(sv('line',{x1:L,x2:W-R,y1:top+ph,y2:top+ph,stroke:'#cfe0db'}));
  if(o.goal!=null&&o.goal<=mx){var gy=top+ph-ph*o.goal/mx;
    g.append(sv('line',{x1:L,x2:W-R,y1:gy,y2:gy,stroke:'#0f766e','stroke-dasharray':'4 3','stroke-opacity':'.6'}))}
  days.forEach(function(ds,i){
    var cx=L+slot*i+slot/2,v=vals[i];
    if(v!=null){var h=Math.max(2,ph*Math.min(v,mx)/mx);
      g.append(sv('rect',{x:cx-bw/2,y:top+ph-h,width:bw,height:h,rx:5,fill:o.color||'#0f766e'}));
      g.append(sv('text',{x:cx,y:top+ph-h-5,'text-anchor':'middle','font-size':o.fs||11,fill:'#16302d'},o.fmt?o.fmt(v):String(v)))}
    else g.append(sv('text',{x:cx,y:top+ph-4,'text-anchor':'middle','font-size':11,fill:'#9bb2ad'},'\u2013'));
    var dt=parseDs(ds);
    g.append(sv('text',{x:cx,y:H-22,'text-anchor':'middle','font-size':11,fill:'#5d7a76'},WD[dt.getDay()]));
    g.append(sv('text',{x:cx,y:H-8,'text-anchor':'middle','font-size':10,fill:'#9bb2ad'},String(dt.getDate())))});
  host.append(g)}
function avg(a){var x=a.filter(function(v){return v!=null});return x.length?x.reduce(function(s,v){return s+v},0)/x.length:null}
function fix1(v){return v==null?'\u2014':(Math.round(v*10)/10).toString()}
function renderReport(){
  var days=lastDays(7),recs=days.map(function(d){return S.days[d]});
  var sl=recs.map(function(r){return r&&r.sleep!=null?r.sleep:null});
  var wt=recs.map(function(r){return r?(r.water||0):null});
  var md=recs.map(function(r){return r&&r.mood?r.mood:null});
  var ci=recs.filter(function(r){return r&&r.ci}).length;
  var hit=wt.filter(function(v){return v!=null&&v>=S.profile.waterGoal}).length;
  var sum=$('#rpSummary');sum.textContent='';
  var grid=el('div',{class:'grid2'});
  [[fix1(avg(sl)),'\u1015\u103b\u1019\u103a\u1038\u1019\u103b\u103e \u1021\u102d\u1015\u103a\u1001\u103b\u102d\u1014\u103a (\u1014\u102c\u101b\u102e)'],[ci+'/7','Check-in \u101c\u102f\u1015\u103a\u1001\u1032\u1037\u101e\u1031\u102c\u101b\u1000\u103a'],[hit+'/7','\u101b\u1031\u101b\u100a\u103a\u1019\u103e\u1014\u103a\u1038\u1001\u103b\u1000\u103a \u1015\u103c\u100a\u1037\u103a\u101e\u1031\u102c\u101b\u1000\u103a'],[fix1(avg(md)),'\u1015\u103b\u1019\u103a\u1038\u1019\u103b\u103e \u1005\u102d\u1010\u103a\u1021\u1001\u103c\u1031\u1021\u1014\u1031 (\u1041-\u1045)']]
    .forEach(function(x){grid.append(el('div',{class:'stat'},el('strong',{text:x[0]}),el('span',{text:x[1]})))});
  sum.append(grid);
  var smax=Math.max(10,Math.ceil(Math.max.apply(null,sl.filter(function(v){return v!=null}).concat([S.profile.sleepGoal]))+1));
  drawChart($('#chSleep'),days,sl,{max:smax,goal:S.profile.sleepGoal,label:'\u1021\u102d\u1015\u103a\u1001\u103b\u102d\u1014\u103a'});
  var wmax=Math.max(S.profile.waterGoal,Math.max.apply(null,wt.filter(function(v){return v!=null}).concat([0])))+1;
  drawChart($('#chWater'),days,wt,{max:wmax,goal:S.profile.waterGoal,color:'#2b8ccf',label:'\u101b\u1031\u101e\u1031\u102c\u1000\u103a\u1001\u103d\u1000\u103a'});
  drawChart($('#chMood'),days,md,{max:5,color:'#e0a43a',fs:15,fmt:function(v){return MOODS[v-1]},label:'\u1005\u102d\u1010\u103a\u1021\u1001\u103c\u1031\u1021\u1014\u1031'})}

/* ---------- REMINDERS ---------- */
function isPast(r){if(!r.date)return false;var p=r.date.split('-').map(Number);return new Date(p[0],p[1]-1,p[2],r.h,r.m)<=new Date()}
function syncReminders(){
  var list=S.reminders.map(function(r){return{id:r.id,title:(TYPES[r.type]||TYPES.other).i+' '+r.title,h:r.h,m:r.m,on:!!r.on&&!isPast(r),date:r.date||''}});
  var n=N();if(n&&n.scheduleReminders){try{n.scheduleReminders(JSON.stringify(list))}catch(e){}}}
window.__notifChanged=function(){if(tab==='reminders')renderReminders()};
function renderReminders(){
  var b=$('#notifBanner');b.textContent='';var n=N();
  if(!n){b.append(el('div',{class:'alert',text:'\u1024\u1014\u1031\u101b\u102c (browser) \u1010\u103d\u1004\u103a Notification \u1019\u1015\u102d\u102f\u1037\u1014\u102d\u102f\u1004\u103a\u1015\u102b\u104b Android App \u1011\u1032\u1010\u103d\u1004\u103a\u101e\u102c \u1021\u101c\u102f\u1015\u103a\u101c\u102f\u1015\u103a\u1015\u102b\u1019\u101a\u103a\u104b'}))}
  else if(n.notificationsEnabled&&!n.notificationsEnabled()){
    b.append(el('div',{class:'alert'},el('div',{text:'\ud83d\udd14 \u1016\u102f\u1014\u103a\u1038 Notification \u1015\u102d\u1010\u103a\u1011\u102c\u1038\u1015\u102b\u1010\u101a\u103a\u104b Reminder \u1010\u103d\u1031 \u1021\u101e\u102d\u1015\u1031\u1038\u1016\u102d\u102f\u1037 \u1016\u103d\u1004\u1037\u103a\u1015\u1031\u1038\u101b\u1015\u102b\u1019\u101a\u103a\u104b'}),
      el('button',{class:'btn sm',style:'margin-top:8px',text:'Notification \u1016\u103d\u1004\u1037\u103a\u1019\u101a\u103a',onclick:function(){n.requestNotificationPermission()}})))}
  var box=$('#remList');box.textContent='';
  var sorted=S.reminders.slice().sort(function(a,b){return ((a.date||'')+pad(a.h)+pad(a.m)).localeCompare((b.date||'')+pad(b.h)+pad(b.m))});
  if(!sorted.length)box.append(el('p',{class:'mut',text:'Reminder \u1019\u101b\u103e\u102d\u101e\u1031\u1038\u1015\u102b\u104b'}));
  sorted.forEach(function(r){
    var past=isPast(r),T=TYPES[r.type]||TYPES.other;
    box.append(el('div',{class:'item'},
      el('input',{type:'checkbox',checked:!!r.on&&!past,disabled:past,onchange:function(e){r.on=e.target.checked;save();syncReminders()}}),
      el('div',{class:'t'},el('div',{text:T.i+' '+r.title}),el('div',{class:'s',text:(r.date?r.date:'\u1014\u1031\u1037\u1005\u1009\u103a')+' \u00b7 '+pad(r.h)+':'+pad(r.m)+(past?' \u00b7 \u1000\u103b\u1031\u102c\u103a\u101e\u103d\u102c\u1038\u1015\u103c\u102e':'')})),
      el('button',{class:'x','aria-label':'\u1016\u103b\u1000\u103a',text:'\u2715',onclick:function(){S.reminders=S.reminders.filter(function(x){return x.id!==r.id});save();syncReminders();renderReminders()}})))})}
function addReminder(type,title,h,m,date){
  S.reminders.push({id:nextId(),type:type,title:(title||(TYPES[type]||TYPES.other).t||'Reminder').slice(0,60),h:h,m:m,on:true,date:date||''})}
function onAddReminder(){
  var type=$('#rmType').value,t=$('#rmTime').value,date=type==='appt'?$('#rmDate').value:'';
  if(!/^\d{2}:\d{2}$/.test(t)){toast('\u1021\u1001\u103b\u102d\u1014\u103a \u101b\u103d\u1031\u1038\u1015\u102b');return}
  if(type==='appt'&&!date){toast('\u101b\u1000\u103a\u1005\u103d\u1032 \u101b\u103d\u1031\u1038\u1015\u102b');return}
  var hm=t.split(':').map(Number);
  addReminder(type,$('#rmTitle').value.trim(),hm[0],hm[1],date);
  if(date&&isPast(S.reminders[S.reminders.length-1])){S.reminders.pop();toast('\u1000\u103b\u1031\u102c\u103a\u101e\u103d\u102c\u1038\u1015\u103c\u102e\u1038\u101e\u1031\u102c \u1021\u1001\u103b\u102d\u1014\u103a\u1016\u103c\u1005\u103a\u1014\u1031\u1015\u102b\u1010\u101a\u103a');return}
  $('#rmTitle').value='';save();syncReminders();renderReminders();toast('\u1011\u100a\u1037\u103a\u1015\u103c\u102e\u1038\u1015\u102b\u1015\u103c\u102e \u2713')}
function onPreset(){
  var P=[['water','\u101b\u1031\u1010\u1005\u103a\u1001\u103d\u1000\u103a \u101e\u1031\u102c\u1000\u103a\u1015\u102b',10,0],['water','\u101b\u1031\u1010\u1005\u103a\u1001\u103d\u1000\u103a \u101e\u1031\u102c\u1000\u103a\u1015\u102b',14,0],['water','\u101b\u1031\u1010\u1005\u103a\u1001\u103d\u1000\u103a \u101e\u1031\u102c\u1000\u103a\u1015\u102b',18,0],['sleep','\u1021\u102d\u1015\u103a\u1001\u103b\u102d\u1014\u103a\u1021\u1010\u103d\u1000\u103a \u1015\u103c\u1004\u103a\u1006\u1004\u103a\u1015\u102b',21,30]],added=0;
  P.forEach(function(p){var dup=S.reminders.some(function(r){return r.type===p[0]&&r.h===p[2]&&r.m===p[3]&&!r.date});if(!dup){addReminder(p[0],p[1],p[2],p[3]);added++}});
  save();syncReminders();renderReminders();toast(added?added+' \u1001\u102f \u1011\u100a\u1037\u103a\u1015\u103c\u102e\u1038\u1015\u102b\u1015\u103c\u102e':'\u1011\u100a\u1037\u103a\u1015\u103c\u102e\u1038\u101e\u102c\u1038 \u1016\u103c\u1005\u103a\u1015\u102b\u1010\u101a\u103a')}

/* ---------- AI ---------- */
f

/*
 * package com.netz.ReconTxns.Controller;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.RequestMapping; import
 * org.springframework.web.bind.annotation.RequestMethod; import
 * org.springframework.web.bind.annotation.RestController; import
 * com.netz.ReconTxns.Repository.SwitchStanCheckRepository;
 * 
 * @RestController public class SwitchStanCheckController {
 * 
 * @Autowired private SwitchStanCheckRepository switchStanCheckRepo;
 * 
 * @RequestMapping(value = "/laststanInsert1/{txdate}", method =
 * RequestMethod.GET, headers = "Accept=application/json") public void
 * laststanInsert1(@PathVariable String txdate) {
 * switchStanCheckRepo.lastStanInsert1(txdate); }
 * 
 * @RequestMapping(value = "/laststanInsert2/{txdate}", method =
 * RequestMethod.GET, headers = "Accept=application/json") public void
 * laststanInsert2(@PathVariable String txdate) {
 * switchStanCheckRepo.lastStanInsert2(txdate); }
 * 
 * @RequestMapping(value = "/laststanInsert3/{txdate}", method =
 * RequestMethod.GET, headers = "Accept=application/json") public void
 * laststanInsert3(@PathVariable String txdate) {
 * switchStanCheckRepo.lastStanInsert3(txdate); }
 * 
 * @RequestMapping(value = "/laststanUpdate/{txdate}/{condate}", method =
 * RequestMethod.GET, headers = "Accept=application/json") public void
 * laststanUpdate(@PathVariable String txdate,@PathVariable String condate) {
 * switchStanCheckRepo.lastStanUpdate(txdate,condate); }
 * 
 * @RequestMapping(value = "/laststanDelete/{txdate}", method =
 * RequestMethod.GET, headers = "Accept=application/json") public void
 * laststanDelete(@PathVariable String txdate) {
 * switchStanCheckRepo.lastStanDelete(txdate); } }
 */
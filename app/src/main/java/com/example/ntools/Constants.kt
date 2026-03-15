package com.example.ntools

//Patterns
const val regex_ipv4_address = ("((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))")

//Services
const val ftp = "FTP"
const val ssh = "SSH"
const val telnet = "Telnet"
const val smtp = "SMTP"
const val dns = "DNS"
const val http_ = "HTTP"
const val pop3 = "POP3"
const val imap = "IMAP"
const val https_ = "HTTPS"
const val smb = "SMB"
const val mysql = "MySQL"
const val rdp = "RDP"
const val postgresql = "PostgreSQL"
const val http_proxy = "HTTP-Proxy"

//Text
const val error_occurred = "Error occurred"
const val from = "from"
const val host_unreachable = "host unreachable"
const val ms = "ms"
const val not_available = "no available"
const val none = "none"
const val packets = "packets"
const val ping = "ping"
const val please_enter_an_ip_address_or_hostname = "please enter an IP address or hostname"
const val time = "time"
const val transmitted = "transmitted"
const val unable_to_resolve = "Unable to resolve"
const val unknown = "unknown"
const val unreachable = "unreachable"
const val search_not_available = "search not available"

//URL
const val api_ipify_org = "https://api.ipify.org"

//Values
const val default_camera_side = 380
const val default_camera_width = 640
const val default_camera_height = 480
//const val default_gateway_address = "192.168.1.1"
const val default_host_address = "192.168.1.2"
const val default_network_address = "0.0.0.0"

const val default_ping_command= "$ping -c 1"
const val default_ping_no_response_value = "* * *"
const val default_rows_limit = 9
const val default_timeout_value = 200
const val null_value = "null"
const val quad9_dns_address = "9.9.9.9"
const val timeout_between_pings_value = 1000L
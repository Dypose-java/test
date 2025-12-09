FROM ubuntu
COPY print.sh /print.sh
RUN chmod 555 print.sh
ENTRYPOINT ["/print.sh"]

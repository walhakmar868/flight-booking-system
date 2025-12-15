package com.iit.flightbooking.mappers;

import com.iit.flightbooking.dtos.TicketDto;
import com.iit.flightbooking.entities.Ticket;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-15T21:51:47+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class TicketMapperImpl implements TicketMapper {

    @Override
    public TicketDto toDto(Ticket ticket) {
        if ( ticket == null ) {
            return null;
        }

        TicketDto.TicketDtoBuilder ticketDto = TicketDto.builder();

        if ( ticket.getId() != null ) {
            ticketDto.id( Long.parseLong( ticket.getId() ) );
        }
        ticketDto.createdAt( ticket.getCreatedAt() );
        ticketDto.ticketStatus( ticket.getTicketStatus() );
        ticketDto.price( ticket.getPrice() );

        return ticketDto.build();
    }

    @Override
    public List<TicketDto> toDto(List<Ticket> tickets) {
        if ( tickets == null ) {
            return null;
        }

        List<TicketDto> list = new ArrayList<TicketDto>( tickets.size() );
        for ( Ticket ticket : tickets ) {
            list.add( toDto( ticket ) );
        }

        return list;
    }

    @Override
    public Ticket toEntity(TicketDto dto) {
        if ( dto == null ) {
            return null;
        }

        Ticket.TicketBuilder ticket = Ticket.builder();

        if ( dto.getId() != null ) {
            ticket.id( String.valueOf( dto.getId() ) );
        }
        ticket.createdAt( dto.getCreatedAt() );
        ticket.ticketStatus( dto.getTicketStatus() );
        ticket.price( dto.getPrice() );

        return ticket.build();
    }

    @Override
    public List<Ticket> toEntity(List<TicketDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Ticket> list = new ArrayList<Ticket>( dtos.size() );
        for ( TicketDto ticketDto : dtos ) {
            list.add( toEntity( ticketDto ) );
        }

        return list;
    }
}

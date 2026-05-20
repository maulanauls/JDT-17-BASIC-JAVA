package com.indivaragroup.movie.logic;

import com.indivaragroup.movie.dto.PlayListDTO;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class PlayListEveryYear {


    public void getFavoritePlayList() {

        ArrayList<PlayListDTO> listCode = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            PlayListDTO playListDTO = new PlayListDTO();
            playListDTO.setReleaseCode("REL-" + i);
            playListDTO.setReleaseDate(new Date());
            listCode.add(playListDTO);
        }

        ArrayList<PlayListDTO> listReleaseCode = new ArrayList<>();


        Calendar calendar = Calendar.getInstance();

        for (PlayListDTO item : listCode) {

            calendar.setTime(item.getReleaseDate());

            int year = calendar.get(Calendar.YEAR);

            if (year == 2026) {

                listReleaseCode.add(item);

            }

        }

        System.out.println("INI LIST CODE FAVORITE GUE ---" + listReleaseCode);

    }
}

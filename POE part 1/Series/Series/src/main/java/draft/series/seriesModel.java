/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package draft.series;

/**
 *
 * @author RC_Student_lab
 */
public class seriesModel {
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public String numberOfEpisodes;

    public seriesModel(String id, String name, String age, String episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }
}

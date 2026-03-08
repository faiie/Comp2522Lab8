package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class WordList
{
    private final List<String> countries;

    public WordList() throws IOException
    {
        countries = new ArrayList<>();
    }

    public List<String> getCountries()
    {
        return countries;
    }

}

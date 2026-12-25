// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_businessglossaryservice_glossary_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.BusinessGlossaryServiceClient;
import com.google.cloud.dataplex.v1.Glossary;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateGlossary {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String glossaryId = "example-glossary_id";
    String projectId = "example-project_id";
    createGlossary(locationId, glossaryId, projectId);
  }

  public static void createGlossary(String locationId, String glossaryId, String projectId)
      throws Exception {
    // Initialize the client that manages Dataplex business glossaries.
    try (BusinessGlossaryServiceClient client = BusinessGlossaryServiceClient.create()) {
      Glossary glossary =
          Glossary.newBuilder()
              .setDisplayName("Sample Glossary")
              .setDescription("A glossary for business concepts")
              .build();
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // CreateGlossary is a long-running operation. Initiate the request and wait for completion.
      Glossary response =
          client.createGlossaryAsync(parent, glossary, glossaryId).get(5, TimeUnit.MINUTES);
      System.out.println("Created glossary: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateGlossary request failed for glossary "
              + glossaryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: CreateGlossary request failed for glossary "
                + glossaryId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: CreateGlossary operation failed for glossary "
                + glossaryId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: CreateGlossary operation was interrupted for glossary "
              + glossaryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: CreateGlossary operation timed out for glossary "
              + glossaryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_businessglossaryservice_glossary_create]
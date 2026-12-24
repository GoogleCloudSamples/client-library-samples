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

package com.google.cloud.translate.v3beta1;

// [START translate_v3beta1_translationservice_glossary_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.translate.v3beta1.DeleteGlossaryResponse;
import com.google.cloud.translate.v3beta1.GlossaryName;
import com.google.cloud.translate.v3beta1.TranslationServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteGlossary {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String glossaryId = "example-glossary_id";
    deleteGlossary(projectId, locationId, glossaryId);
  }

  public static void deleteGlossary(String projectId, String locationId, String glossaryId)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name = GlossaryName.of(projectId, locationId, glossaryId).toString();

      // DeleteGlossary is a long-running operation; wait for it to complete.
      DeleteGlossaryResponse response =
          client.deleteGlossaryAsync(name).get(300, TimeUnit.SECONDS);

      System.out.println("Deleted glossary: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteGlossary request failed for glossary "
              + glossaryId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: DeleteGlossary operation interrupted or timed out for glossary "
              + glossaryId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteGlossary request failed for glossary "
                + glossaryId
                + " in project "
                + projectId
                + ", location "
                + locationId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteGlossary operation failed for glossary "
                + glossaryId
                + " in project "
                + projectId
                + ", location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (IOException e) {
      System.err.println(
          "Error: TranslationServiceClient creation failed for glossary "
              + glossaryId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END translate_v3beta1_translationservice_glossary_delete]
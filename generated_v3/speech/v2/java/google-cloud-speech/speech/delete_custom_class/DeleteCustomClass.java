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

package com.google.cloud.speech.v2;

// [START speech_v2_speech_customclass_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.CustomClass;
import com.google.cloud.speech.v2.CustomClassName;
import com.google.cloud.speech.v2.DeleteCustomClassRequest;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteCustomClass {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String customClassId = "example-custom-class-id";
    deleteCustomClass(projectId, locationId, customClassId);
  }

  public static void deleteCustomClass(String projectId, String locationId, String customClassId)
      throws Exception {
    SpeechSettings.Builder speechSettingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      speechSettingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }
    SpeechSettings speechSettings = speechSettingsBuilder.build();

    try (SpeechClient client = SpeechClient.create(speechSettings)) {
      String name = CustomClassName.of(projectId, locationId, customClassId).toString();

      DeleteCustomClassRequest request =
          DeleteCustomClassRequest.newBuilder()
              .setName(name)
              .build();

      // DeleteCustomClass is a long-running operation; wait for resolution.
      CustomClass response = client.deleteCustomClassAsync(request).get();
      System.out.println("Deleted custom class: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteCustomClass request failed for custom class %s in location %s and"
                  + " project %s: %s",
              customClassId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteCustomClass request failed for custom class %s in location %s and"
                    + " project %s: %s",
                customClassId, locationId, projectId, e.getCause().getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteCustomClass operation failed for custom class %s in location %s and"
                    + " project %s: %s",
                customClassId, locationId, projectId, e.getMessage()));
      }
    }
  }
}
// [END speech_v2_speech_customclass_delete]
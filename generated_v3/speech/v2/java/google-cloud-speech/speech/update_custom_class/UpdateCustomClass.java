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

// [START speech_v2_speech_customclass_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateCustomClass {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String customClassId = "example-custom-class-id";
    updateCustomClass(projectId, locationId, customClassId);
  }

  public static void updateCustomClass(String projectId, String locationId, String customClassId)
      throws Exception {
    SpeechSettings.Builder speechSettingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      speechSettingsBuilder.setEndpoint(locationId + "-speech.googleapis.com:443");
    }
    SpeechSettings speechSettings = speechSettingsBuilder.build();

    try (SpeechClient client = SpeechClient.create(speechSettings)) {
      CustomClass customClass =
          CustomClass.newBuilder()
              .setName(CustomClassName.of(projectId, locationId, customClassId).toString())
              .setDisplayName("Updated Custom Class")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // UpdateCustomClass is a long-running operation; wait for it to complete.
      CustomClass response =
          client.updateCustomClassAsync(customClass, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated custom class: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCustomClass request failed for custom class "
              + customClassId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UpdateCustomClass operation interrupted for custom class "
              + customClassId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateCustomClass operation failed for custom class "
              + customClassId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: UpdateCustomClass operation timed out for custom class "
              + customClassId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create SpeechClient for project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END speech_v2_speech_customclass_update]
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

package com.google.cloud.livestream.v1;

// [START livestream_v1_livestreamservice_input_get]
import com.google.cloud.video.livestream.v1.Input;
import com.google.cloud.video.livestream.v1.InputName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;

public class GetInput {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String inputId = "example-input-id";
    getInput(projectId, locationId, inputId);
  }

  public static void getInput(String projectId, String locationId, String inputId)
      throws IOException {
    try (LivestreamServiceClient livestreamServiceClient = LivestreamServiceClient.create()) {
      String name = InputName.of(projectId, locationId, inputId).toString();
      Input response = livestreamServiceClient.getInput(name);
      System.out.println("Retrieved input: " + response.getName());
    }
  }
}
// [END livestream_v1_livestreamservice_input_get]
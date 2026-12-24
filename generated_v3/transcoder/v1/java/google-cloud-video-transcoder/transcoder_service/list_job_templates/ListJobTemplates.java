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

package com.google.cloud.transcoder.v1;

// [START transcoder_v1_transcoderservice_jobtemplates_list]
import com.google.cloud.video.transcoder.v1.JobTemplate;
import com.google.cloud.video.transcoder.v1.LocationName;
import com.google.cloud.video.transcoder.v1.TranscoderServiceClient;
import java.io.IOException;

public class ListJobTemplates {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listJobTemplates(projectId, locationId);
  }

  public static void listJobTemplates(String projectId, String locationId) throws IOException {
    // Initialize client that will be used to send requests across multiple calls.
    try (TranscoderServiceClient client = TranscoderServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (JobTemplate template : client.listJobTemplates(parent).iterateAll()) {
        System.out.println("Job template: " + template.getName());
      }
    }
  }
}
// [END transcoder_v1_transcoderservice_jobtemplates_list]
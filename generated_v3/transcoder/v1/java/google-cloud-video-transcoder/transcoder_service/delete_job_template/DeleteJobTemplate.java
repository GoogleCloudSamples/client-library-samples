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

// [START transcoder_v1_transcoderservice_jobtemplate_delete]
import com.google.cloud.video.transcoder.v1.JobTemplateName;
import com.google.cloud.video.transcoder.v1.TranscoderServiceClient;
import java.io.IOException;

public class DeleteJobTemplate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobTemplateId = "example-job-template-id";
    deleteJobTemplate(projectId, locationId, jobTemplateId);
  }

  // Deletes an existing job template in the specified location.
  public static void deleteJobTemplate(String projectId, String locationId, String jobTemplateId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (TranscoderServiceClient client = TranscoderServiceClient.create()) {
      String name = JobTemplateName.format(projectId, locationId, jobTemplateId);

      client.deleteJobTemplate(name);
      System.out.println("Deleted job template: " + name);
    }
  }
}
// [END transcoder_v1_transcoderservice_jobtemplate_delete]
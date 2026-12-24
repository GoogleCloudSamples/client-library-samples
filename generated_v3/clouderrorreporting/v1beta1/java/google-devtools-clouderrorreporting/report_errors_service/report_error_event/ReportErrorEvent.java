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

package com.google.cloud.clouderrorreporting.v1beta1;

// [START clouderrorreporting_v1beta1_reporterrorsservice_report_error_event]
import com.google.devtools.clouderrorreporting.v1beta1.ProjectName;
import com.google.devtools.clouderrorreporting.v1beta1.ReportErrorEventResponse;
import com.google.devtools.clouderrorreporting.v1beta1.ReportErrorsServiceClient;
import com.google.devtools.clouderrorreporting.v1beta1.ReportedErrorEvent;
import com.google.devtools.clouderrorreporting.v1beta1.ServiceContext;
import java.io.IOException;

public class ReportErrorEvent {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    reportErrorEvent(projectId);
  }

  public static void reportErrorEvent(String projectId) throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ReportErrorsServiceClient client = ReportErrorsServiceClient.create()) {
      String projectName = ProjectName.of(projectId).toString();

      ServiceContext serviceContext =
          ServiceContext.newBuilder().setService("example-service").build();

      ReportedErrorEvent event =
          ReportedErrorEvent.newBuilder()
              .setServiceContext(serviceContext)
              .setMessage(
                  "java.lang.Exception: Example error occurred\n"
                      + "\tat com.google.cloud.clouderrorreporting.v1beta1.ReportErrorEvent.reportErrorEvent(ReportErrorEvent.java:30)")
              .build();

      ReportErrorEventResponse response = client.reportErrorEvent(projectName, event);
      System.out.println("Event reported for project: " + projectName);
    }
  }
}
// [END clouderrorreporting_v1beta1_reporterrorsservice_report_error_event]
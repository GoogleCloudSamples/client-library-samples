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

package com.google.cloud.talent.v4;

// [START jobs_v4_eventservice_clientevent_create]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

public class CreateClientEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String jobId = "example-job-id";

    if (args.length >= 3) {
      projectId = args[0];
      tenantId = args[1];
      jobId = args[2];
    }

    createClientEvent(projectId, tenantId, jobId);
  }

  public static void createClientEvent(String projectId, String tenantId, String jobId)
      throws IOException {
    try (EventServiceClient client = EventServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();

      Instant now = Instant.now();
      Timestamp createTime =
          Timestamp.newBuilder().setSeconds(now.getEpochSecond()).setNanos(now.getNano()).build();

      String jobName = JobName.of(projectId, tenantId, jobId).toString();
      JobEvent jobEvent =
          JobEvent.newBuilder()
              .setType(JobEvent.JobEventType.VIEW)
              .addJobs(jobName)
              .build();

      ClientEvent clientEvent =
          ClientEvent.newBuilder()
              .setRequestId(UUID.randomUUID().toString())
              .setEventId(UUID.randomUUID().toString())
              .setCreateTime(createTime)
              .setJobEvent(jobEvent)
              .build();

      ClientEvent response = client.createClientEvent(parent, clientEvent);
      System.out.println("Created client event: " + response.getEventId());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateClientEvent failed for job "
              + jobId
              + " under tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_eventservice_clientevent_create]
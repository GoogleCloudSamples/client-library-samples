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

package com.google.cloud.talent.v4beta1;

// [START jobs_v4beta1_eventservice_clientevent_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.ClientEvent;
import com.google.cloud.talent.v4beta1.EventServiceClient;
import com.google.cloud.talent.v4beta1.JobEvent;
import com.google.cloud.talent.v4beta1.TenantName;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

public class CreateClientEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String jobId = "example-job_id";
    createClientEvent(projectId, tenantId, jobId);
  }

  public static void createClientEvent(String projectId, String tenantId, String jobId)
      throws Exception {
    try (EventServiceClient client = EventServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();

      Instant now = Instant.now();
      Timestamp createTime =
          Timestamp.newBuilder().setSeconds(now.getEpochSecond()).setNanos(now.getNano()).build();

      JobEvent jobEvent =
          JobEvent.newBuilder()
              .setType(JobEvent.JobEventType.VIEW)
              .addJobs(String.format("projects/%s/tenants/%s/jobs/%s", projectId, tenantId, jobId))
              .build();

      ClientEvent clientEvent =
          ClientEvent.newBuilder()
              .setEventId(UUID.randomUUID().toString())
              .setRequestId(UUID.randomUUID().toString())
              .setCreateTime(createTime)
              .setJobEvent(jobEvent)
              .build();

      ClientEvent response = client.createClientEvent(parent, clientEvent);
      System.out.println("Created client event: " + response.getEventId());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateClientEvent request failed for job "
              + jobId
              + " in tenant "
              + tenantId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_eventservice_clientevent_create]
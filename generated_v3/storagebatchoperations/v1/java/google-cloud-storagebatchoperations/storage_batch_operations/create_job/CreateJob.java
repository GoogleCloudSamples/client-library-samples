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

package com.google.cloud.storagebatchoperations.v1;

// [START storagebatchoperations_v1_storagebatchoperations_job_create]
import com.google.cloud.storagebatchoperations.v1.BucketList;
import com.google.cloud.storagebatchoperations.v1.Job;
import com.google.cloud.storagebatchoperations.v1.PrefixList;
import com.google.cloud.storagebatchoperations.v1.PutObjectHold;
import com.google.cloud.storagebatchoperations.v1.StorageBatchOperationsClient;
import java.util.concurrent.TimeUnit;

public class CreateJob {

  public static void main(String[] args) throws Exception {
    String jobId = "example-job-id";
    String projectId = "example-project-id";
    String locationId = "global";
    createJob(jobId, projectId, locationId);
  }

  /** Creates a Storage Batch Operations job and waits for it to complete. */
  public static void createJob(String jobId, String projectId, String locationId) throws Exception {
    try (StorageBatchOperationsClient client = StorageBatchOperationsClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      PrefixList prefixList = PrefixList.newBuilder()
          .addIncludedObjectPrefixes("")
          .build();

      BucketList.Bucket bucket = BucketList.Bucket.newBuilder()
          .setBucket(projectId + "-sbo")
          .setPrefixList(prefixList)
          .build();

      BucketList bucketList = BucketList.newBuilder()
          .addBuckets(bucket)
          .build();

      PutObjectHold putObjectHold = PutObjectHold.newBuilder()
          .setTemporaryHold(PutObjectHold.HoldStatus.SET)
          .setEventBasedHold(PutObjectHold.HoldStatus.UNSET)
          .build();

      Job job = Job.newBuilder()
          .setDescription("Batch operation to configure object holds")
          .setBucketList(bucketList)
          .setPutObjectHold(putObjectHold)
          .build();

      // Submit the create job request and wait for the long-running operation to complete.
      Job createdJob = client.createJobAsync(parent, job, jobId).get(10, TimeUnit.MINUTES);
      System.out.println("Job created: " + createdJob.getName());
    }
  }
}
// [END storagebatchoperations_v1_storagebatchoperations_job_create]
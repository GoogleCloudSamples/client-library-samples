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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_batchcontroller_batch_create]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.dataproc.v1.Batch;
import com.google.cloud.dataproc.v1.BatchControllerClient;
import com.google.cloud.dataproc.v1.BatchControllerSettings;
import com.google.cloud.dataproc.v1.BatchOperationMetadata;
import com.google.cloud.dataproc.v1.SparkBatch;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateBatch {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String batchId = "example-batch-id";
    createBatch(projectId, locationId, batchId);
  }

  public static void createBatch(String projectId, String locationId, String batchId)
      throws IOException, ExecutionException, InterruptedException {
    BatchControllerSettings batchControllerSettings =
        BatchControllerSettings.newBuilder()
            .setEndpoint(String.format("%s-dataproc.googleapis.com:443", locationId))
            .build();

    try (BatchControllerClient client = BatchControllerClient.create(batchControllerSettings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      SparkBatch sparkBatch =
          SparkBatch.newBuilder()
              .setMainClass("org.apache.spark.examples.SparkPi")
              .addJarFileUris("file:///usr/lib/spark/examples/jars/spark-examples.jar")
              .addArgs("1000")
              .build();

      Batch batch = Batch.newBuilder().setSparkBatch(sparkBatch).build();

      OperationFuture<Batch, BatchOperationMetadata> operation =
          client.createBatchAsync(parent, batch, batchId);
      Batch response = operation.get();
      System.out.printf("Batch created: %s%n", response.getName());
    }
  }
}
// [END dataproc_v1_batchcontroller_batch_create]
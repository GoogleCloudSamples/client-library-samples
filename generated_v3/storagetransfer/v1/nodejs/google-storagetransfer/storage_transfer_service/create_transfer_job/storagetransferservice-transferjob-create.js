/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START storagetransfer_v1_storagetransferservice_transferjob_create]

const {StorageTransferServiceClient} = require('@google-cloud/storage-transfer');
const {status} = require('@grpc/grpc-js');

const client = new StorageTransferServiceClient();

/**
 * Use the createTransferJob method
 *
 * @param {string} projectId - The ID of the Google Cloud project that owns the transfer job.
 * @param {string} sourceBucketId - The name of the Google Cloud Storage bucket to transfer data from.
 * @param {string} sinkBucketId - The name of the Google Cloud Storage bucket to transfer data to.
 */
async function createTransferJob(projectId, sourceBucketId, sinkBucketId) {
  try {
    const transferJob = {
      projectId,
      description: 'Sample transfer job between Cloud Storage buckets',
      status: 'ENABLED',
      transferSpec: {
        gcsDataSource: {
          bucketName: sourceBucketId,
        },
        gcsDataSink: {
          bucketName: sinkBucketId,
        },
      },
    };

    const [response] = await client.createTransferJob({transferJob});
    console.log(`Created transfer job: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the transfer job does not already exist: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the project and storage buckets exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTransferJob request failed for project ${projectId} with source bucket ${sourceBucketId} and sink bucket ${sinkBucketId}: ${err.message}`
      );
    }
  }
}

// [END storagetransfer_v1_storagetransferservice_transferjob_create]

module.exports = { createTransferJob };
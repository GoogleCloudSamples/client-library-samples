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

// [START storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]

const {StorageBatchOperationsClient} = require('@google-cloud/storagebatchoperations');
const {status} = require('@grpc/grpc-js');

const client = new StorageBatchOperationsClient();

/**
 * Lists bucket operations for a batch job.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} jobId - The ID of the batch job to list bucket operations for.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function listBucketOperations(projectId, jobId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/jobs/${jobId}`;

    const [operations] = await client.listBucketOperations({parent});

    if (!operations || operations.length === 0) {
      console.log(`No bucket operations found for job: ${jobId}`);
      return;
    }

    for (const operation of operations) {
      console.log(`Bucket operation: ${operation.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListBucketOperations request failed for job ${jobId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]

module.exports = { listBucketOperations };
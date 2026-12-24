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

// [START run_v2_workerpools_set_iam_policy]

const {WorkerPoolsClient} = require('@google-cloud/run');
const {status} = require('@grpc/grpc-js');

const client = new WorkerPoolsClient();

/**
 * Use the setIamPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the WorkerPool is located.
 * @param {string} workerPoolId - The identifier of the WorkerPool.
 */
async function setIamPolicy(projectId, locationId, workerPoolId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/workerPools/${workerPoolId}`;
    const policy = {
      bindings: [
        {
          role: 'roles/run.viewer',
          members: [
            `serviceAccount:${projectId}-compute@developer.gserviceaccount.com`,
          ],
        },
      ],
    };
    const updateMask = {
      paths: ['bindings'],
    };

    const [response] = await client.setIamPolicy({
      resource,
      policy,
      updateMask,
    });

    console.log(`Updated IAM policy with etag: ${response.etag}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetIamPolicy request failed for worker pool ${workerPoolId} at ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END run_v2_workerpools_set_iam_policy]

module.exports = { setIamPolicy };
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

// [START sqladmin_v1_sqlinstancesservice_perform_disk_shrink]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: 'rest'});
const operationsClient = new SqlOperationsServiceClient({fallback: 'rest'});

/**
 * Performs a disk shrink operation on a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID on which to perform disk shrink.
 */
async function performDiskShrink(projectId, instanceId) {
  try {
    const body = {
      targetSizeGb: 100,
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.performDiskShrink(request);
    console.log(`Initiated disk shrink operation: ${operation.name}`);

    // Poll the long-running operation until completion.
    let currentOperation = operation;
    while (currentOperation.status !== 'DONE' && currentOperation.status !== 3) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [currentOperation] = await operationsClient.get({
        project: projectId,
        operation: currentOperation.name,
      });
    }

    if (currentOperation.error) {
      const errorMessage =
        currentOperation.error.errors?.[0]?.message ||
        JSON.stringify(currentOperation.error);
      throw new Error(`Disk shrink operation failed: ${errorMessage}`);
    }
    console.log(`Disk shrink operation completed with status: ${currentOperation.status}`);
  } catch (err) {
    console.error(
      `error: performDiskShrink failed for project=${projectId}, instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { performDiskShrink };
// [END sqladmin_v1_sqlinstancesservice_perform_disk_shrink]
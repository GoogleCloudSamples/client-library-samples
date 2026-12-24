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

// [START apphub_v1_apphub_workload_create]
'use strict';

const {AppHubClient} = require('@google-cloud/apphub');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a workload in an App Hub application.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the application is located (for example, 'us-central1').
 * @param {string} applicationId - The ID of the application (for example, 'example-application-id').
 * @param {string} workloadId - The ID of the workload (for example, 'example-workload-id').
 * @param {string} discoveredWorkloadId - The server-generated ID of the discovered workload (for example, 'example-discovered-workload-id').
 */
async function createWorkload(projectId, locationId, applicationId, workloadId, discoveredWorkloadId) {
  const client = new AppHubClient();

  try {
    const parent = `projects/${projectId}/locations/${locationId}/applications/${applicationId}`;
    const workload = {
      discoveredWorkload: `projects/${projectId}/locations/${locationId}/discoveredWorkloads/${discoveredWorkloadId}`,
      displayName: 'Example Workload',
      description: 'Workload created with AppHub',
    };

    const [operation] = await client.createWorkload({
      parent,
      workloadId,
      workload,
    });

    const [response] = await operation.promise();
    console.log(`Created workload: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Workload ${workloadId} already exists:`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error('Resource not found:', err.message);
    } else {
      console.error('Failed to create workload:', err.message);
    }
    throw err;
  }
}

module.exports = { createWorkload };
// [END apphub_v1_apphub_workload_create]
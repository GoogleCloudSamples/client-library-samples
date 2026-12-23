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

// [START apphub_v1_apphub_workload_delete]
'use strict';

const {AppHubClient} = require('@google-cloud/apphub');

const client = new AppHubClient();

/**
 * Deletes a Workload from an Application.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} applicationId - ID of the Application (for example, 'example-application-id')
 * @param {string} workloadId - ID of the Workload (for example, 'example-workload-id')
 */
async function deleteWorkload(projectId, locationId, applicationId, workloadId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/applications/${applicationId}/workloads/${workloadId}`;
    const [operation] = await client.deleteWorkload({name});
    await operation.promise();
    console.log(`Workload deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete workload ${workloadId} in application ${applicationId} (project=${projectId}, location=${locationId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { deleteWorkload };
// [END apphub_v1_apphub_workload_delete]
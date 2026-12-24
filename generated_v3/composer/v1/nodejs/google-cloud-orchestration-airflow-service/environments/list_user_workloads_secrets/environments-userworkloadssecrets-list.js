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

// [START composer_v1_environments_userworkloadssecrets_list]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Lists user workloads Secrets in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} environmentId - ID of the Cloud Composer environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen (for example, 'example-environment').
 */
async function listUserWorkloadsSecrets(projectId, locationId, environmentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const [secrets] = await client.listUserWorkloadsSecrets({ parent });

    for (const secret of secrets) {
      console.log(`Secret: ${secret.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Environment not found (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listUserWorkloadsSecrets };
// [END composer_v1_environments_userworkloadssecrets_list]
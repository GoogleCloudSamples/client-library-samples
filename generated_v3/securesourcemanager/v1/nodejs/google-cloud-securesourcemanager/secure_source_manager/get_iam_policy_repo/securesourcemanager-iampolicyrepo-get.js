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

// [START securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the IAM policy for a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Secure Source Manager repository.
 * @param {string} locationId - The Google Cloud region where the Secure Source Manager repository resides (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Secure Source Manager repository. Must be 4-63 characters, matching regex [a-z][0-9]-.
 */
async function getIamPolicyRepo(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  const resource = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

  try {
    const [policy] = await client.getIamPolicyRepo({
      resource,
    });

    console.log(`Retrieved IAM policy for repository: ${resource}`);
    console.log(`Policy version: ${policy.version}`);
    console.log(`Policy bindings count: ${policy.bindings ? policy.bindings.length : 0}`);

    return policy;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Repository not found: ${resource}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied for repository: ${resource}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to get IAM policy: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getIamPolicyRepo };
// [END securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]
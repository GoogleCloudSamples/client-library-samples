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

// [START securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Use the setIamPolicyRepo method
 *
 * @param {string} projectId - The Google Cloud project ID hosting the repository.
 * @param {string} locationId - The Google Cloud region where the repository is located.
 * @param {string} repositoryId - The identifier of the repository to set the IAM policy for.
 */
async function setIamPolicyRepo(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  const resource = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

  try {
    // Retrieve the existing IAM policy to preserve the etag
    const [currentPolicy] = await client.getIamPolicyRepo({
      resource: resource,
    });

    const bindings = currentPolicy.bindings || [];
    bindings.push({
      role: 'roles/securesourcemanager.repoReader',
      members: [`serviceAccount:${projectId}@appspot.gserviceaccount.com`],
    });

    const policy = {
      bindings: bindings,
      etag: currentPolicy.etag,
    };

    const updateMask = {
      paths: ['bindings'],
    };

    const request = {
      resource: resource,
      policy: policy,
      updateMask: updateMask,
    };

    const [response] = await client.setIamPolicyRepo(request);

    console.log(`Set IAM policy for repository: ${resource}`);
    console.log(`Policy etag: ${response.etag}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Repository not found: ${resource}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing: ${resource}`);
    } else {
      console.error(`API error encountered: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setIamPolicyRepo };
// [END securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]
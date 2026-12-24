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

// [START securesourcemanager_v1_securesourcemanager_test_iam_permissions_repo]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Tests IAM permissions on a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the repository is hosted.
 * @param {string} repositoryId - The ID of the repository to test IAM permissions on.
 */
async function testIamPermissionsRepo(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const resource = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const permissions = ['securesourcemanager.repositories.get'];

    const request = {
      resource,
      permissions,
    };

    const [response] = await client.testIamPermissionsRepo(request);
    console.log(`Allowed permissions: ${JSON.stringify(response.permissions)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else {
      console.error(`error: Failed to test IAM permissions (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { testIamPermissionsRepo };
// [END securesourcemanager_v1_securesourcemanager_test_iam_permissions_repo]
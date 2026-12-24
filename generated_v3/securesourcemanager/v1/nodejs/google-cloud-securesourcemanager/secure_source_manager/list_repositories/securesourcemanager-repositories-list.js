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

// [START securesourcemanager_v1_securesourcemanager_repositories_list]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

const client = new SecureSourceManagerClient({fallback: 'rest'});

/**
 * Lists Secure Source Manager repositories in a Google Cloud project and region.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance and repositories are hosted.
 * @param {string} instanceId - The ID of the Secure Source Manager instance.
 */
async function listRepositories(projectId, locationId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const instance = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const request = {
      parent,
      instance,
    };

    const [repositories] = await client.listRepositories(request);

    for (const repository of repositories) {
      console.log(`Repository: ${repository.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance or location not found (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list repositories (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listRepositories };
// [END securesourcemanager_v1_securesourcemanager_repositories_list]
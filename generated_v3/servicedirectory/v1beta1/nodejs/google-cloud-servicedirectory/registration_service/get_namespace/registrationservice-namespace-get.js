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

// [START servicedirectory_v1beta1_registrationservice_namespace_get]
'use strict';

const {RegistrationServiceClient} = require('@google-cloud/service-directory').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new RegistrationServiceClient();

/**
 * Retrieves a Service Directory namespace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the namespace resides (for example, 'us-central1').
 * @param {string} namespaceId - The resource ID of the Service Directory namespace to retrieve.
 */
async function getNamespace(projectId, locationId, namespaceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/namespaces/${namespaceId}`;
    const request = {
      name,
    };

    const [response] = await client.getNamespace(request);
    console.log(`Namespace name: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: namespace not found (project=${projectId}, location=${locationId}, namespace=${namespaceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, namespace=${namespaceId}): ${err.message}`);
    } else {
      console.error(`error: failed to get namespace (project=${projectId}, location=${locationId}, namespace=${namespaceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getNamespace };
// [END servicedirectory_v1beta1_registrationservice_namespace_get]
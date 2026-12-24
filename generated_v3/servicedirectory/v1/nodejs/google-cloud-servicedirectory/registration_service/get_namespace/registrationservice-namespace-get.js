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

// [START servicedirectory_v1_registrationservice_namespace_get]
'use strict';

const {RegistrationServiceClient} = require('@google-cloud/service-directory');

const client = new RegistrationServiceClient();

/**
 * Retrieves a Service Directory namespace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the namespace.
 * @param {string} namespaceId - The resource ID of the namespace to retrieve.
 */
async function getNamespace(projectId, locationId, namespaceId) {
  try {
    const name = client.namespacePath(projectId, locationId, namespaceId);

    const [namespace] = await client.getNamespace({
      name,
    });

    console.log(`Namespace retrieved: ${namespace.name}`);
    if (namespace.uid) {
      console.log(`UID: ${namespace.uid}`);
    }
  } catch (err) {
    console.error(
      `error: failed to get namespace ${namespaceId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getNamespace };
// [END servicedirectory_v1_registrationservice_namespace_get]
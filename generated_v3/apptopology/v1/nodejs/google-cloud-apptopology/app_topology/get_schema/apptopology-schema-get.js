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

'use strict';

// [START apptopology_v1_apptopology_schema_get]

const {AppTopologyClient} = require('@google-cloud/apptopology');
const {status} = require('@grpc/grpc-js');

const client = new AppTopologyClient();

/**
 * Use the getSchema method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located. Must be 'global'.
 * @param {string} domainId - The pre-defined topology domain identifier (for example, 'SRE', 'DEVOPS', or 'SECURITY').
 */
async function getSchema(projectId, locationId, domainId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/domains/${domainId}/schema`;
    const [response] = await client.getSchema({name});

    console.log(`Schema name: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetSchema request failed for schema in domain ${domainId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END apptopology_v1_apptopology_schema_get]

module.exports = { getSchema };
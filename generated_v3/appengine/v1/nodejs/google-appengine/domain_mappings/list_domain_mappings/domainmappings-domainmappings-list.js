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

// [START appengine_v1_domainmappings_domainmappings_list]

const {DomainMappingsClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new DomainMappingsClient();

/**
 * Lists domain mappings for an App Engine application.
 *
 * @param {string} projectId - The Google Cloud project ID with an existing App Engine application.
 */
async function listDomainMappings(projectId) {
  try {
    const parent = `apps/${projectId}`;

    const [domainMappings] = await client.listDomainMappings({parent});

    if (domainMappings.length === 0) {
      console.log(`No domain mappings found for application ${parent}.`);
      return;
    }

    for (const mapping of domainMappings) {
      console.log(`Domain mapping ID: ${mapping.id}`);
      console.log(`Resource name: ${mapping.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDomainMappings request failed for application apps/${projectId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_domainmappings_domainmappings_list]

module.exports = { listDomainMappings };
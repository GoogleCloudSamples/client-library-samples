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

// [START domains_v1alpha2_domains_registrations_list]

const {DomainsClient} = require('@google-cloud/domains');
const {status} = require('@grpc/grpc-js');

const client = new DomainsClient();

/**
 * Lists Cloud Domains registrations in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located.
 */
async function listRegistrations(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    const [registrations] = await client.listRegistrations(request);

    if (registrations.length === 0) {
      console.log('No registrations found.');
      return;
    }

    console.log('Registrations:');
    for (const registration of registrations) {
      console.log(`Domain: ${registration.domainName}`);
      console.log(`Resource name: ${registration.name}`);
      console.log(`State: ${registration.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the specified project and location exist: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the caller has sufficient permissions in the target project: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListRegistrations request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END domains_v1alpha2_domains_registrations_list]

module.exports = { listRegistrations };
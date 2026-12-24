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

// [START networksecurity_v1_firewallactivation_firewallendpointassociations_list]

const {FirewallActivationClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new FirewallActivationClient();

/**
 * Lists firewall endpoint associations in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 */
async function listFirewallEndpointAssociations(projectId, locationId) {
  try {
    // Firewall endpoint associations are zonal resources; default to a zone if global is specified.
    if (locationId === 'global') {
      locationId = 'us-central1-a';
    }

    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [associations] = await client.listFirewallEndpointAssociations(request);
    if (associations.length === 0) {
      console.log(`No firewall endpoint associations found in ${locationId}.`);
    } else {
      for (const association of associations) {
        console.log(`Firewall Endpoint Association: ${association.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListFirewallEndpointAssociations request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_firewallactivation_firewallendpointassociations_list]

module.exports = { listFirewallEndpointAssociations };
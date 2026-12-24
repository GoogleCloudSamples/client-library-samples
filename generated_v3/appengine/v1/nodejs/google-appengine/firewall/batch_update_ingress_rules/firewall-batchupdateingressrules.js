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

// [START appengine_v1_firewall_ingressrules_batchupdate]

const {FirewallClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new FirewallClient();

/**
 * Use the batchUpdateIngressRules method
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the App Engine application.
 */
async function batchUpdateIngressRules(projectId) {
  try {
    const ingressRules = [
      {
        priority: 1000,
        action: 'ALLOW',
        sourceRange: '192.0.2.0/24',
        description: 'Allow traffic from demo subnet',
      },
    ];

    const request = {
      name: `apps/${projectId}/firewall/ingressRules`,
      ingressRules,
    };

    const [response] = await client.batchUpdateIngressRules(request);

    console.log(`Updated firewall ingress rules for project: ${projectId}`);
    for (const rule of response.ingressRules || []) {
      console.log(`Priority: ${rule.priority}, Action: ${rule.action}, Source: ${rule.sourceRange}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchUpdateIngressRules request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_firewall_ingressrules_batchupdate]

module.exports = { batchUpdateIngressRules };
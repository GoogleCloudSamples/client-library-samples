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

// [START appengine_v1_firewall_ingressrule_create]

const {FirewallClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new FirewallClient();

/**
 * Creates an ingress rule in the App Engine firewall.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createIngressRule(projectId) {
  try {
    const parent = `apps/${projectId}`;
    const rule = {
      priority: 1000,
      action: 'ALLOW',
      sourceRange: '192.168.1.0/24',
      description: 'Allow traffic from subnet',
    };

    const [response] = await client.createIngressRule({parent, rule});
    console.log(`Created ingress rule with priority ${response.priority}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the priority is unique or update the existing rule: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the App Engine application exists in the target project: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateIngressRule request failed for project ${projectId}: ${err.message}`
    );
  }
}

// [END appengine_v1_firewall_ingressrule_create]

module.exports = { createIngressRule };
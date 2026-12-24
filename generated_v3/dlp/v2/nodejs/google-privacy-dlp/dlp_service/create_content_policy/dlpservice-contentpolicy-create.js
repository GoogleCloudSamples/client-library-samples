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

// [START dlp_v2_dlpservice_contentpolicy_create]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Creates a content policy in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the resource is located (for example, 'global' or 'us-central1').
 * @param {string} contentPolicyId - The caller-chosen identifier to assign to the content policy.
 */
async function createContentPolicy(projectId, locationId, contentPolicyId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const inspectConfig = {
      infoTypes: [{name: 'EMAIL_ADDRESS'}],
    };
    const infoTypeCondition = {
      infoTypes: {
        infoTypeNames: ['EMAIL_ADDRESS'],
      },
    };
    const policyCondition = {
      infoTypeCondition,
    };
    const policyRule = {
      conditions: [policyCondition],
      action: {returnVerdict: 'BLOCK'},
    };
    const contentPolicy = {
      displayName: 'Sample Content Policy',
      inspectConfig,
      rules: [policyRule],
      defaultAction: {returnVerdict: 'ALLOW'},
    };

    const request = {
      parent,
      contentPolicy,
      contentPolicyId,
    };

    const [response] = await client.createContentPolicy(request);
    console.log(`Created content policy: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the content policy ID is unique: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the project and location exist and are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateContentPolicy request failed for content policy ${contentPolicyId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_contentpolicy_create]

module.exports = {createContentPolicy};
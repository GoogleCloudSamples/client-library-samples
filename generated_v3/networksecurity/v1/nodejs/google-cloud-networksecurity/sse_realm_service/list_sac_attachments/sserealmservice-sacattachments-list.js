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

// [START networksecurity_v1_sserealmservice_sacattachments_list]

const {v1} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const SSERealmServiceClient =
  v1.SSERealmServiceClient || v1.SseRealmServiceClient;

const client = new SSERealmServiceClient();

/**
 * Lists SAC attachments in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 */
async function listSacAttachments(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    const [response] = client.listSACAttachments
      ? await client.listSACAttachments(request)
      : await client.listSacAttachments(request);

    const attachments = Array.isArray(response)
      ? response
      : response?.sacAttachments || response?.sac_attachments || [];

    if (attachments.length === 0) {
      console.log(`No SAC attachments found in ${parent}.`);
      return;
    }

    for (const attachment of attachments) {
      console.log(`SAC attachment: ${attachment.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify account permissions for the parent resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSACAttachments failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_sserealmservice_sacattachments_list]

module.exports = { listSacAttachments };
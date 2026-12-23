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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Use the getComment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} orderId - The ID of the order containing the comment.
 * @param {string} commentId - The ID of the comment to retrieve.
 */
async function getComment(projectId, locationId, orderId, commentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/orders/${orderId}/comments/${commentId}`;
    const request = {
      name,
    };

    const [comment] = await client.getComment(request);
    console.log(`Retrieved comment: ${comment.name}`);
    console.log(`Author: ${comment.author}`);
    console.log(`Text: ${comment.text}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetComment request failed for comment ${commentId} on order ${orderId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_get]

module.exports = { getComment };
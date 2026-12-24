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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_create]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Use the createComment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the order is located.
 * @param {string} orderId - The ID of the order to add the comment to, sourced from an existing order.
 */
async function createComment(projectId, locationId, orderId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/orders/${orderId}`;
    const comment = {
      text: 'Example comment regarding hardware installation requirements.',
    };

    const [operation] = await client.createComment({
      parent,
      comment,
    });
    const [response] = await operation.promise();

    console.log(`Created comment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateComment failed for order ${orderId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_comment_create]

module.exports = { createComment };
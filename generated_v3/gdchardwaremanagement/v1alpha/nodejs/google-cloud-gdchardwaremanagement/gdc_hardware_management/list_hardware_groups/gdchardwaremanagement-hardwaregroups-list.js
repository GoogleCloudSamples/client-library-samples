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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_hardwaregroups_list]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Lists hardware groups for an order.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the order resides.
 * @param {string} orderId - The ID of the order.
 */
async function listHardwareGroups(projectId, locationId, orderId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/orders/${orderId}`;
    const request = {
      parent,
    };

    const [hardwareGroups] = await client.listHardwareGroups(request);

    if (!hardwareGroups || hardwareGroups.length === 0) {
      console.log('No hardware groups found.');
      return;
    }

    for (const group of hardwareGroups) {
      console.log(`Hardware group: ${group.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the order exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListHardwareGroups request failed for order ${orderId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_hardwaregroups_list]

module.exports = { listHardwareGroups };
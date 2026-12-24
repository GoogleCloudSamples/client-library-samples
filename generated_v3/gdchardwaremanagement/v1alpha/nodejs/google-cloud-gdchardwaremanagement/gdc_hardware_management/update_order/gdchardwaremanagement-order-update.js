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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_update]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Use the updateOrder method
 *
 * @param {string} projectId - The ID of the Google Cloud project.
 * @param {string} locationId - The Google Cloud location of the order.
 * @param {string} orderId - The ID of the order to update.
 */
async function updateOrder(projectId, locationId, orderId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };
    const order = {
      name: `projects/${projectId}/locations/${locationId}/orders/${orderId}`,
      displayName: 'Updated Order Display Name',
    };

    const [operation] = await client.updateOrder({
      order,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated order: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateOrder request failed for order ${orderId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_update]

module.exports = { updateOrder };
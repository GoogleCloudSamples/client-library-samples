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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Use the deleteOrder method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the order is located.
 * @param {string} orderId - The ID of the order to delete. This identifier is caller-chosen or server-generated upon order creation.
 */
async function deleteOrder(projectId, locationId, orderId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/orders/${orderId}`;

    // Initiates the deletion and waits for the long-running operation to complete.
    const [operation] = await client.deleteOrder({name});
    await operation.promise();

    console.log(`Deleted order: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteOrder request failed for order ${orderId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_delete]

module.exports = { deleteOrder };
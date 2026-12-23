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

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_get]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Use the getOrder method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} orderId - The ID of the order to retrieve. Must start with a lowercase character, contain at most 63 lowercase letters, numbers, and hyphens, and not start or end with a hyphen.
 */
async function getOrder(projectId, locationId, orderId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/orders/${orderId}`;
    const [order] = await client.getOrder({name});

    console.log(`Order name: ${order.name}`);
    console.log(`Order state: ${order.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetOrder request failed for order ${orderId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_order_get]

module.exports = { getOrder };
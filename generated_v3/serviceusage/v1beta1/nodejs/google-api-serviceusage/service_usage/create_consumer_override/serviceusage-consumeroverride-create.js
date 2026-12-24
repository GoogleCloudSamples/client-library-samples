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

// [START serviceusage_v1beta1_serviceusage_consumeroverride_create]

const {v1beta1} = require('@google-cloud/service-usage');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.ServiceUsageClient();

/**
 * Creates a consumer quota override for a quota limit.
 *
 * @param {string} parent - The resource name of the parent quota limit.
 */
async function createConsumerOverride(parent) {
  try {
    // Delete existing overrides on the quota limit before creating a new one.
    const [existingOverrides] = await client.listConsumerOverrides({parent});
    for (const item of existingOverrides) {
      const [deleteOperation] = await client.deleteConsumerOverride({
        name: item.name,
        force: true,
      });
      await deleteOperation.promise();
    }

    const override = {
      overrideValue: '100',
    };

    const [operation] = await client.createConsumerOverride({
      parent,
      override,
      force: true,
    });
    const [response] = await operation.promise();

    console.log(`Created consumer override: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that an override does not already exist for this quota limit: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent quota limit exists and the resource name is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateConsumerOverride request failed for parent resource ${parent}: ${err.message}`
      );
    }
  }
}

// [END serviceusage_v1beta1_serviceusage_consumeroverride_create]

module.exports = {createConsumerOverride};
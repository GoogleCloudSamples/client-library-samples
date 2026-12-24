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

// [START serviceusage_v1beta1_serviceusage_consumeroverride_update]

const {ServiceUsageClient} = require('@google-cloud/service-usage').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new ServiceUsageClient();

/**
 * Updates a consumer quota override.
 *
 * @param {string} name - The resource name of the consumer override to update, in the format projects/{project}/services/{service}/consumerQuotaMetrics/{metric}/limits/{limit}/consumerOverrides/{override}.
 */
async function updateConsumerOverride(name) {
  try {
    const override = {
      overrideValue: 100,
    };
    const updateMask = {
      paths: ['override_value'],
    };

    const request = {
      name,
      override,
      updateMask,
    };

    const [operation] = await client.updateConsumerOverride(request);
    const [response] = await operation.promise();

    console.log(`Updated consumer override: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateConsumerOverride request failed for resource ${name}: ${err.message}`
      );
    }
  }
}

// [END serviceusage_v1beta1_serviceusage_consumeroverride_update]

module.exports = { updateConsumerOverride };
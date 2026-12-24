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

// [START networkservices_v1_depservice_lbtrafficextension_create]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Creates an LB traffic extension.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or 'global') where the LbTrafficExtension is created.
 * @param {string} lbTrafficExtensionId - The user-provided identifier of the LbTrafficExtension resource.
 * @param {string} backendServiceId - The ID of the Compute Engine backend service that runs the extension callout.
 * @param {string} forwardingRuleId - The ID of the Compute Engine forwarding rule to attach to the traffic extension.
 */
async function createLbTrafficExtension(projectId, locationId, lbTrafficExtensionId, backendServiceId, forwardingRuleId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const forwardingRuleUri =
      locationId === 'global'
        ? `projects/${projectId}/global/forwardingRules/${forwardingRuleId}`
        : `projects/${projectId}/regions/${locationId}/forwardingRules/${forwardingRuleId}`;

    const backendServiceUri =
      locationId === 'global'
        ? `https://www.googleapis.com/compute/v1/projects/${projectId}/global/backendServices/${backendServiceId}`
        : `https://www.googleapis.com/compute/v1/projects/${projectId}/regions/${locationId}/backendServices/${backendServiceId}`;

    const extension = {
      name: 'extension-1',
      authority: 'ext-service.example.com',
      service: backendServiceUri,
      supportedEvents: ['REQUEST_HEADERS'],
      timeout: {
        seconds: 0,
        nanos: 100000000,
      },
      failOpen: false,
    };

    const extensionChain = {
      name: 'extension-chain-1',
      matchCondition: {
        celExpression: 'true',
      },
      extensions: [extension],
    };

    const lbTrafficExtension = {
      loadBalancingScheme: 'INTERNAL_MANAGED',
      forwardingRules: [forwardingRuleUri],
      extensionChains: [extensionChain],
    };

    const request = {
      parent,
      lbTrafficExtensionId,
      lbTrafficExtension,
    };

    const [operation] = await client.createLbTrafficExtension(request);
    const [response] = await operation.promise();

    console.log(`Created LB traffic extension: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource ID is unique and try again: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource and dependent resources exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateLbTrafficExtension request failed for traffic extension ${lbTrafficExtensionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_depservice_lbtrafficextension_create]

module.exports = { createLbTrafficExtension };
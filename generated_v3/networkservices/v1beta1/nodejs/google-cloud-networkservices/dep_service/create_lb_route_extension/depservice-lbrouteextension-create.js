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

// [START networkservices_v1beta1_depservice_lbrouteextension_create]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Creates an LbRouteExtension resource in Network Services.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or 'global') where the resource is located.
 * @param {string} lbRouteExtensionId - Identifier of the LbRouteExtension resource to create.
 * @param {string} forwardingRuleId - Identifier of the existing Compute Engine forwarding rule to attach the extension to.
 * @param {string} backendServiceId - Identifier of the existing Compute Engine backend service running the extension callout service.
 */
async function createLbRouteExtension(projectId, locationId, lbRouteExtensionId, forwardingRuleId, backendServiceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const forwardingRulePath = locationId === 'global'
      ? `projects/${projectId}/global/forwardingRules/${forwardingRuleId}`
      : `projects/${projectId}/regions/${locationId}/forwardingRules/${forwardingRuleId}`;

    const backendServiceUri = locationId === 'global'
      ? `https://www.googleapis.com/compute/v1/projects/${projectId}/global/backendServices/${backendServiceId}`
      : `https://www.googleapis.com/compute/v1/projects/${projectId}/regions/${locationId}/backendServices/${backendServiceId}`;

    const extension = {
      name: 'route-ext-1',
      authority: 'ext-service.example.com',
      service: backendServiceUri,
      timeout: {
        seconds: 0,
        nanos: 100000000,
      },
      failOpen: false,
    };

    const extensionChain = {
      name: 'default-chain',
      matchCondition: {
        celExpression: 'true',
      },
      extensions: [extension],
    };

    const lbRouteExtension = {
      forwardingRules: [forwardingRulePath],
      loadBalancingScheme: 'INTERNAL_MANAGED',
      extensionChains: [extensionChain],
    };

    const request = {
      parent,
      lbRouteExtensionId,
      lbRouteExtension,
    };

    const [operation] = await client.createLbRouteExtension(request);
    const [response] = await operation.promise();

    console.log(`Created LB Route Extension: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the route extension identifier is unique: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent location and referenced resources exist and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateLbRouteExtension request failed for route extension ${lbRouteExtensionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1beta1_depservice_lbrouteextension_create]

module.exports = { createLbRouteExtension };
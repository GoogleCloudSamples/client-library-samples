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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Creates an Event Threat Detection custom module for a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the custom module (for example, 'global').
 */
async function createEventThreatDetectionCustomModule(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    // Construct a google.protobuf.Struct representation for the module configuration.
    const severityField = {stringValue: 'LOW'};
    const descriptionField = {
      stringValue: 'Flag interactions with sample bad IP address.',
    };
    const metadataStruct = {
      fields: {
        severity: severityField,
        description: descriptionField,
      },
    };

    const ipField = {stringValue: '192.0.2.1'};
    const ipsList = {
      values: [ipField],
    };

    const moduleConfig = {
      fields: {
        metadata: {structValue: metadataStruct},
        ips: {listValue: ipsList},
      },
    };

    const eventThreatDetectionCustomModule = {
      displayName: 'Example Bad IP Detection Module',
      enablementState: 'ENABLED',
      type: 'CONFIGURABLE_BAD_IP',
      config: moduleConfig,
    };

    const [response] = await client.createEventThreatDetectionCustomModule({
      parent,
      eventThreatDetectionCustomModule,
    });

    console.log(`Created Event Threat Detection custom module: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the custom module display name is unique: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the module configuration and arguments are valid: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent project and location exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: createEventThreatDetectionCustomModule request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]

module.exports = { createEventThreatDetectionCustomModule };
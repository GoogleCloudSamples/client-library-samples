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

// [START vpcaccess_v1_vpcaccessservice_connector_get]
'use strict';

const {VpcAccessServiceClient} = require('@google-cloud/vpc-access');
const {status} = require('@grpc/grpc-js');

const client = new VpcAccessServiceClient();

/**
 * Retrieves a Serverless VPC Access connector.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the VPC connector is located.
 * @param {string} connectorId - The ID of the Serverless VPC Access connector to retrieve.
 */
async function getConnector(projectId, locationId, connectorId) {
  try {
    const name = client.connectorPath(projectId, locationId, connectorId);

    const [connector] = await client.getConnector({name});

    console.log(`Connector: ${connector.name}`);
    console.log(`State: ${connector.state}`);
    console.log(`Network: ${connector.network}`);
    console.log(`IP CIDR range: ${connector.ipCidrRange}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: connector ${connectorId} not found in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing connector ${connectorId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to retrieve connector ${connectorId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getConnector };
// [END vpcaccess_v1_vpcaccessservice_connector_get]
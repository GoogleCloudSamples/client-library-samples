# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START servicemanagement_v1_servicemanager_generate_config_report]
import sys

from google.api import service_pb2
import google.api_core.exceptions
from google.cloud import servicemanagement_v1
from google.protobuf import any_pb2

client = servicemanagement_v1.ServiceManagerClient()


def generate_config_report(service_name: str) -> None:
    """Generate a configuration report for a managed service.

    Args:
        service_name: The name of the service to generate the configuration report for.
    """
    service = service_pb2.Service(
        name=service_name,
        title="Demo Service",
    )
    new_config = any_pb2.Any()
    new_config.Pack(service)

    request = servicemanagement_v1.GenerateConfigReportRequest(
        new_config=new_config,
    )

    try:
        response = client.generate_config_report(request=request)
        print(f"Generated configuration report ID: {response.id}")
        print(f"Service name: {response.service_name}")
        print(f"Change reports count: {len(response.change_reports)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the service exists and the service name is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GenerateConfigReport request failed for service {service_name}: {e}",
            file=sys.stderr,
        )
# [END servicemanagement_v1_servicemanager_generate_config_report]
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

# [START networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.DnsThreatDetectorServiceClient()


def get_dns_threat_detector(
    project_id: str, location_id: str, dns_threat_detector_id: str
) -> None:
    """Retrieves details of a DNS threat detector.

    Args:
        project_id: The Google Cloud project ID where the DNS threat detector is hosted.
        location_id: The Google Cloud location ID (for example, 'global').
        dns_threat_detector_id: The identifier of the DNS threat detector to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dnsThreatDetectors/{dns_threat_detector_id}"
    )

    request = network_security_v1.GetDnsThreatDetectorRequest(name=name)

    try:
        response = client.get_dns_threat_detector(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Provider: {response.provider.name}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get DNS threat detector "
            f"(project_id={project_id}, location_id={location_id}, "
            f"dns_threat_detector_id={dns_threat_detector_id}): {error.message}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]
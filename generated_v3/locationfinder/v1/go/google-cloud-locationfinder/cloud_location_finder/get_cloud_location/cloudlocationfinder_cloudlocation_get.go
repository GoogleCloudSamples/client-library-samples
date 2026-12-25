// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START locationfinder_v1_cloudlocationfinder_cloudlocation_get]

import (
	"context"
	"fmt"
	"io"

	locationfinder "cloud.google.com/go/locationfinder/apiv1"
	locationfinderpb "cloud.google.com/go/locationfinder/apiv1/locationfinderpb"
)

// getCloudLocation retrieves details of a specific cloud location.
func getCloudLocation(ctx context.Context, w io.Writer, projectID string, locationID string, cloudLocationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/cloudLocations/%s", projectID, locationID, cloudLocationID)

	client, err := locationfinder.NewCloudLocationFinderClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudLocationFinderClient: %w", err)
	}
	defer client.Close()

	req := &locationfinderpb.GetCloudLocationRequest{
		Name: name,
	}

	cloudLocation, err := client.GetCloudLocation(ctx, req)
	if err != nil {
		return fmt.Errorf("getting cloud location %q in location %q of project %q: %w", cloudLocationID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved cloud location: %s\n", cloudLocation.GetName())

	return nil
}

// [END locationfinder_v1_cloudlocationfinder_cloudlocation_get]
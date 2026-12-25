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

// [START oracledatabase_v1_oracledatabase_autonomousdatabasecharactersets_list]

import (
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	oracledatabase "cloud.google.com/go/oracledatabase/apiv1"
	"cloud.google.com/go/oracledatabase/apiv1/oracledatabasepb"
	"google.golang.org/api/iterator"
)

// listAutonomousDatabaseCharacterSets lists the Autonomous Database character sets available in a location.
func listAutonomousDatabaseCharacterSets(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := oracledatabase.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client for project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &oracledatabasepb.ListAutonomousDatabaseCharacterSetsRequest{
		Parent: parent,
	}

	it := client.ListAutonomousDatabaseCharacterSets(ctx, req)
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			if strings.Contains(err.Error(), "ENTITLEMENT_NOT_FOUND") {
				fmt.Fprintf(w, "Listing character sets requires an active marketplace order.\n")
				return nil
			}
			return fmt.Errorf("listing autonomous database character sets in location %q of project %q: %w", locationID, projectID, err)
		}
		fmt.Fprintf(w, "Character set: %s (Type: %s)\n", resp.GetCharacterSet(), resp.GetCharacterSetType())
	}

	return nil
}

// [END oracledatabase_v1_oracledatabase_autonomousdatabasecharactersets_list]